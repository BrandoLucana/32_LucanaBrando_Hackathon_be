package com.example.demo.service;

import com.example.demo.entity.Students;
import com.example.demo.entity.Ubigeo;
import com.example.demo.repository.StudentsRepository;
import com.example.demo.repository.UbigeoRepository;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentsService {

    private final StudentsRepository studentsRepository;
    private final UbigeoRepository ubigeoRepository;

    public StudentsService(StudentsRepository studentsRepository, UbigeoRepository ubigeoRepository) {
        this.studentsRepository = studentsRepository;
        this.ubigeoRepository = ubigeoRepository;
    }

    public List<Students> findAll() {
        return studentsRepository.findAll();
    }

    public Optional<Students> findById(Integer id) {
        return studentsRepository.findById(id);
    }

    public Students save(Students student) {
        return studentsRepository.save(student);
    }

    public Students update(Integer id, Students studentDetails) {
        Students student = studentsRepository.findById(id).orElseThrow();
        student.setFirstName(studentDetails.getFirstName());
        student.setLastName(studentDetails.getLastName());
        student.setDocumentType(studentDetails.getDocumentType());
        student.setNumerDoc(studentDetails.getNumerDoc());
        student.setEmail(studentDetails.getEmail());
        student.setPhone(studentDetails.getPhone());
        student.setAdress(studentDetails.getAdress());
        student.setUbigeo(studentDetails.getUbigeo());
        return studentsRepository.save(student);
    }

    public void delete(Integer id) {
        studentsRepository.deleteById(id);
    }

    public void importExcel(MultipartFile file) throws IOException {
        List<Students> students = new ArrayList<>();
        Workbook workbook = new XSSFWorkbook(file.getInputStream());
        Sheet sheet = workbook.getSheetAt(0);

        for (Row row : sheet) {
            if (row.getRowNum() == 0) continue;

            Students student = new Students();
            student.setFirstName(getCellValue(row.getCell(0)));
            student.setLastName(getCellValue(row.getCell(1)));
            student.setDocumentType(getCellValue(row.getCell(2)));
            student.setNumerDoc(getCellValue(row.getCell(3)));
            student.setEmail(getCellValue(row.getCell(4)));
            student.setPhone(getCellValue(row.getCell(5)));
            student.setAdress(getCellValue(row.getCell(6)));

            String ubigeoId = getCellValue(row.getCell(7));
            Ubigeo ubigeo = ubigeoRepository.findById(ubigeoId).orElse(null);
            student.setUbigeo(ubigeo);

            students.add(student);
        }

        workbook.close();
        studentsRepository.saveAll(students);
    }

    private String getCellValue(Cell cell) {
        if (cell == null) return "";
        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue();
            case NUMERIC -> String.valueOf((long) cell.getNumericCellValue());
            case BOOLEAN -> String.valueOf(cell.getBooleanCellValue());
            default -> "";
        };
    }

    public ByteArrayInputStream exportExcel() {
        String[] columns = {"ID", "First Name", "Last Name", "Document Type", "Document Number", "Email", "Phone", "Address"};
        Workbook workbook = new XSSFWorkbook();
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        Sheet sheet = workbook.createSheet("Students");
        Row headerRow = sheet.createRow(0);

        for (int col = 0; col < columns.length; col++) {
            Cell cell = headerRow.createCell(col);
            cell.setCellValue(columns[col]);
        }

        List<Students> students = findAll();
        int rowIdx = 1;
        for (Students student : students) {
            Row row = sheet.createRow(rowIdx++);
            row.createCell(0).setCellValue(student.getIdStudents());
            row.createCell(1).setCellValue(student.getFirstName());
            row.createCell(2).setCellValue(student.getLastName());
            row.createCell(3).setCellValue(student.getDocumentType());
            row.createCell(4).setCellValue(student.getNumerDoc());
            row.createCell(5).setCellValue(student.getEmail());
            row.createCell(6).setCellValue(student.getPhone() != null ? student.getPhone() : "");
            row.createCell(7).setCellValue(student.getAdress() != null ? student.getAdress() : "");
        }

        try {
            workbook.write(out);
            workbook.close();
        } catch (IOException e) {
            throw new RuntimeException("Failed to export Excel", e);
        }

        return new ByteArrayInputStream(out.toByteArray());
    }

    public ByteArrayInputStream exportPdf() {
        Document document = new Document();
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            PdfWriter.getInstance(document, out);
            document.open();

            com.itextpdf.text.Font font = FontFactory.getFont(FontFactory.COURIER, 12, BaseColor.BLACK);
            Paragraph title = new Paragraph("Students List", font);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);
            document.add(Chunk.NEWLINE);

            PdfPTable table = new PdfPTable(8);
            table.setWidthPercentage(100);

            String[] headers = {"ID", "First Name", "Last Name", "Doc Type", "Doc Number", "Email", "Phone", "Address"};
            for (String header : headers) {
                PdfPCell cell = new PdfPCell(new Phrase(header, font));
                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                table.addCell(cell);
            }

            List<Students> students = findAll();
            for (Students student : students) {
                table.addCell(String.valueOf(student.getIdStudents()));
                table.addCell(student.getFirstName());
                table.addCell(student.getLastName());
                table.addCell(student.getDocumentType());
                table.addCell(student.getNumerDoc());
                table.addCell(student.getEmail());
                table.addCell(student.getPhone() != null ? student.getPhone() : "");
                table.addCell(student.getAdress() != null ? student.getAdress() : "");
            }

            document.add(table);
            document.close();

        } catch (DocumentException e) {
            throw new RuntimeException("Failed to export PDF", e);
        }

        return new ByteArrayInputStream(out.toByteArray());
    }
}
