
package mx.com.gda.bitacora.cotizacion.service.impl;

import java.io.ByteArrayOutputStream;
import java.util.Base64;
import java.util.List;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletResponse;
import mx.com.gda.bitacora.cotizacion.service.ExcelBitacoraExporterService;

@Service
public class ExcelBitacoraExporterServiceImpl implements ExcelBitacoraExporterService {

	@Override
    public String exportar(HttpServletResponse response, List<String[]> rows, String marca, String fechaFiltro, String[] headers ) throws Exception {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Bitácora Cotización");

        CellStyle titleStyle = workbook.createCellStyle();
        Font boldFont = workbook.createFont();
        boldFont.setBold(true);
        titleStyle.setFont(boldFont);

        // Primera fila: encabezado con filtros
        Row filtroRow = sheet.createRow(0);
        filtroRow.createCell(0).setCellValue("Marca:");
        filtroRow.createCell(1).setCellValue(marca);
        filtroRow.createCell(3).setCellValue("Fecha:");
        filtroRow.createCell(4).setCellValue(fechaFiltro);

        for (Cell cell : filtroRow) {
            if (cell != null) cell.setCellStyle(titleStyle);
        }

        

        CellStyle headerStyle = workbook.createCellStyle();
        Font headerFont = workbook.createFont();
        headerFont.setBold(true);
        headerStyle.setFont(headerFont);
        headerStyle.setAlignment(HorizontalAlignment.CENTER);
        headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        headerStyle.setBorderTop(BorderStyle.THIN);
        headerStyle.setBorderBottom(BorderStyle.THIN);
        headerStyle.setBorderLeft(BorderStyle.THIN);
        headerStyle.setBorderRight(BorderStyle.THIN);

        Row headerRow = sheet.createRow(2);
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }

        CellStyle dataStyle = workbook.createCellStyle();
        dataStyle.setAlignment(HorizontalAlignment.CENTER);
        dataStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        dataStyle.setBorderTop(BorderStyle.THIN);
        dataStyle.setBorderBottom(BorderStyle.THIN);
        dataStyle.setBorderLeft(BorderStyle.THIN);
        dataStyle.setBorderRight(BorderStyle.THIN);

        int rowIdx = 3;
        for (String[] rowData : rows) {
            Row row = sheet.createRow(rowIdx++);
            for (int i = 0; i < rowData.length; i++) {
                Cell cell = row.createCell(i);
                cell.setCellValue(rowData[i]);
                cell.setCellStyle(dataStyle);
            }
        }

        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }

        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=bitacora_cotizacion.xlsx");
        //OutputStream os = response.getOutputStream();
        //workbook.write(os);
        
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        workbook.write(baos);
        workbook.close();
        String base64 = Base64.getEncoder().encodeToString(baos.toByteArray());
        return base64;
        /*os.flush();
        os.close();*/
    }
}
