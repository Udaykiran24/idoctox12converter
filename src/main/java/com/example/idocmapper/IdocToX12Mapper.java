package com.example.idocmapper;

import com.example.idocmapper.model.*;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;

/**
 * Main class for converting IDOC XML to EDI X12 format
 * This implementation uses a custom mapper for demonstration purposes
 */
public class IdocToX12Mapper {
    
    private static final Logger logger = LoggerFactory.getLogger(IdocToX12Mapper.class);
    private static final String DEFAULT_INPUT_FILE = "src/main/resources/sample-idoc.xml";
    private static final String DEFAULT_OUTPUT_FILE = "output/sample-output.x12";
    
    public static void main(String[] args) {
        try {
            String inputFile = DEFAULT_INPUT_FILE;
            String outputFile = DEFAULT_OUTPUT_FILE;
            
            if (args.length >= 1) {
                inputFile = args[0];
            }
            if (args.length >= 2) {
                outputFile = args[1];
            }
            
            logger.info("Starting IDOC to X12 conversion");
            logger.info("Input file: {}", inputFile);
            logger.info("Output file: {}", outputFile);
            
            IdocToX12Mapper mapper = new IdocToX12Mapper();
            String x12Content = mapper.convertIdocToX12(inputFile);
            
            // Ensure output directory exists
            File outputDir = new File(outputFile).getParentFile();
            if (outputDir != null && !outputDir.exists()) {
                outputDir.mkdirs();
            }
            
            // Write to file
            try (PrintWriter writer = new PrintWriter(new FileWriter(outputFile))) {
                writer.print(x12Content);
            }
            
            logger.info("Conversion completed successfully");
            logger.info("X12 output written to: {}", outputFile);
            System.out.println("\nConversion successful!");
            System.out.println("X12 content:\n");
            System.out.println(x12Content);
            
        } catch (Exception e) {
            logger.error("Error during conversion", e);
            e.printStackTrace();
            System.exit(1);
        }
    }
    
    /**
     * Converts IDOC XML file to EDI X12 format
     * @param inputFile Path to IDOC XML file
     * @return X12 formatted string
     */
    public String convertIdocToX12(String inputFile) throws Exception {
        // Read and parse IDOC XML
        IdocDocument idoc = parseIdocXml(inputFile);
        
        // Convert to X12 850 (Purchase Order) format
        return generateX12850(idoc);
    }
    
    /**
     * Parses IDOC XML file using Jackson
     */
    private IdocDocument parseIdocXml(String inputFile) throws Exception {
        XmlMapper mapper = new XmlMapper();
        return mapper.readValue(new File(inputFile), IdocDocument.class);
    }
    
    /**
     * Generates EDI X12 850 (Purchase Order) from IDOC data
     */
    private String generateX12850(IdocDocument idoc) throws Exception {
        StringBuilder x12 = new StringBuilder();
        
        // Parse vendor and customer info
        String senderId = idoc.getHeader() != null && idoc.getHeader().getSenderPartnerNumber() != null 
            ? idoc.getHeader().getSenderPartnerNumber() : "SENDERID";
        String receiver = idoc.getHeader() != null && idoc.getHeader().getReceiverPartnerNumber() != null
            ? idoc.getHeader().getReceiverPartnerNumber() : "RECEIVERID";
        
        String poNumber = "DEFAULT";
        String poDate = new SimpleDateFormat("yyyyMMdd").format(new Date());
        if (idoc.getDocumentHeader() != null && idoc.getDocumentHeader().getPurchaseOrderNumber() != null) {
            poNumber = idoc.getDocumentHeader().getPurchaseOrderNumber();
            // Try to extract date from header
            if (idoc.getDocumentHeader().getDates() != null && !idoc.getDocumentHeader().getDates().isEmpty()) {
                String docDate = idoc.getDocumentHeader().getDates().get(0).getDate();
                if (docDate != null && docDate.length() >= 8) {
                    poDate = docDate;
                }
            }
        }
        
        String vendorName = "DEFAULT_VENDOR";
        String vendorCode = "VENDOR001";
        if (idoc.getDocumentHeader() != null && idoc.getDocumentHeader().getVendorInfo() != null) {
            for (E1edk04 vendor : idoc.getDocumentHeader().getVendorInfo()) {
                if ("WE".equals(vendor.getPartnerFunction()) && vendor.getName() != null) {
                    vendorName = vendor.getName();
                    vendorCode = vendor.getPartnerNumber() != null ? vendor.getPartnerNumber() : "VENDOR001";
                    break;
                }
            }
        }
        
        String customerName = "";
        String customerCode = "";
        if (idoc.getCustomer() != null) {
            customerName = idoc.getCustomer().getName() != null ? idoc.getCustomer().getName() : "";
            customerCode = idoc.getCustomer().getCustomerNumber() != null ? idoc.getCustomer().getCustomerNumber() : "";
        }
        
        // Generate ISA (Interchange Header)
        x12.append(generateISA(senderId, receiver));
        x12.append("~\n");
        
        // Generate GS (Functional Group Header)
        x12.append(generateGS(senderId, receiver));
        x12.append("~\n");
        
        // Generate ST (Transaction Set Header)
        x12.append("ST*850*0001");
        x12.append("~\n");
        
        // Generate BEG (Beginning Segment)
        x12.append(String.format("BEG*00*SA*%s**%s", poNumber, poDate));
        x12.append("~\n");
        
        // Generate N1 segments (Name segments for parties)
        x12.append(String.format("N1*ST*%s*92*%s", vendorName, vendorCode));
        x12.append("~\n");
        
        if (!customerName.isEmpty()) {
            x12.append(String.format("N1*BY*%s*92*%s", customerName, customerCode));
            x12.append("~\n");
        }
        
        // Generate PO1 segments for order lines
        int lineCount = 0;
        if (idoc.getItems() != null) {
            for (E1edp01 item : idoc.getItems()) {
                lineCount++;
                x12.append(generatePO1(item, lineCount));
                x12.append("~\n");
            }
        }
        
        // Generate CTT (Transaction Totals)
        x12.append(String.format("CTT*%d", lineCount));
        x12.append("~\n");
        
        // Generate SE (Transaction Set Trailer) - update with actual segment count
        int segmentCount = 5 + lineCount + (!customerName.isEmpty() ? 1 : 0); // BEG + N1 segments + PO1 lines + CTT + SE
        x12.append(String.format("SE*%d*0001", segmentCount + 1));
        x12.append("~\n");
        
        // Generate GE (Functional Group Trailer)
        x12.append("GE*1*0001");
        x12.append("~\n");
        
        // Generate IEA (Interchange Trailer)
        x12.append("IEA*1*000000001");
        x12.append("~\n");
        
        return x12.toString();
    }
    
    private String generateISA(String senderId, String receiverId) {
        // ISA format: ISA*00*          *00*          *ZZ*SENDERID       *ZZ*RECEIVERID     *YYMMDD*HHMM*^*00501*000000001*0*P*>
        String isaDate = new SimpleDateFormat("yyMMdd").format(new Date());
        String isaTime = new SimpleDateFormat("HHmm").format(new Date());
        
        return String.format("ISA*00*          *00*          *ZZ*%-15s*ZZ*%-15s*%s*%s*^*00501*000000001*0*P*>",
            senderId, receiverId, isaDate, isaTime);
    }
    
    private String generateGS(String senderId, String receiverId) {
        // GS format: GS*PO*SENDERID*RECEIVERID*YYYYMMDD*HHMMSS*X*005010
        String gsDate = new SimpleDateFormat("yyyyMMdd").format(new Date());
        String gsTime = new SimpleDateFormat("HHmmss").format(new Date());
        
        return String.format("GS*PO*%-15s*%-15s*%s*%s*X*005010", senderId, receiverId, gsDate, gsTime);
    }
    
    private String generatePO1(E1edp01 item, int lineNumber) {
        // Extract quantity and net value
        double quantity = 0;
        try {
            quantity = Double.parseDouble(item.getQuantity());
        } catch (NumberFormatException e) {
            quantity = 0;
        }
        
        double unitPrice = 0;
        try {
            String netValue = item.getNetValue();
            if (netValue != null && !netValue.isEmpty()) {
                unitPrice = Double.parseDouble(netValue) / quantity;
            }
        } catch (NumberFormatException e) {
            unitPrice = 0;
        }
        
        // Get customer material number (buyer's item)
        String buyerItem = item.getCustomerMaterial() != null ? item.getCustomerMaterial() : "N/A";
        
        // Get vendor material number
        String vendorItem = item.getMaterialNumber() != null ? item.getMaterialNumber() : "N/A";
        
        // PO1 format: PO1*1*10*EA*100.00*PE*PART-001**VC*MAT-001
        return String.format("PO1*%d*%.0f*%s*%.2f*PE*%s**VC*%s",
            lineNumber,
            quantity,
            item.getUnitOfMeasure() != null ? item.getUnitOfMeasure() : "EA",
            unitPrice,
            buyerItem,
            vendorItem
        );
    }
}

