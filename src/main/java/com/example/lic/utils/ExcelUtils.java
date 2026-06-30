package com.example.lic.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;
import java.nio.file.*;
import java.sql.SQLOutput;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

import com.example.lic.model.Policy;

public final class ExcelUtils {
    private ExcelUtils() {}

    public static final String[] HEADERS = {
            "PolicyHolderName","DateOfBirth","AadharCardNumber","PanCardNumber",
            "PhoneNumber","Height","Weight","PPTAmount","PolicyNumber","policyName",
            "InstalmentDuration","InstalmentAmount","SumAssured",
            "PolicyHolderEmail","NextInstallmentDate"
    };

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ISO_LOCAL_DATE;

    public static void ensureWorkbookExists(Path path) throws IOException {
        if (Files.notExists(path)) {
            try (Workbook wb = new XSSFWorkbook()) {
                Sheet sheet = wb.createSheet("Policies");
                Row header = sheet.createRow(0);
                for (int i = 0; i < HEADERS.length; i++) {
                    Cell c = header.createCell(i);
                    c.setCellValue(HEADERS[i]);
                }
                try (OutputStream os = Files.newOutputStream(path, StandardOpenOption.CREATE_NEW)) {
                    wb.write(os);
                }
            }
        }
    }

    public static synchronized void appendPolicy(Path path, Policy p) throws IOException {
        ensureWorkbookExists(path);
        try (FileInputStream fis = new FileInputStream(path.toFile());
             Workbook wb = new XSSFWorkbook(fis)) {
            Sheet sheet = wb.getSheetAt(0);
            int rowNum = sheet.getLastRowNum() + 1;
            Row row = sheet.createRow(rowNum);

            row.createCell(0).setCellValue(nullSafe(p.getPolicyHolderName()));
            row.createCell(1).setCellValue(p.getDateOfBirth() == null ? "" : p.getDateOfBirth().format(DATE_FMT));
            row.createCell(2).setCellValue(nullSafe(p.getAadharCardNumber()));
            row.createCell(3).setCellValue(nullSafe(p.getPanCardNumber()));
            row.createCell(4).setCellValue(nullSafe(p.getPhoneNumber()));
            if (p.getHeight() != null) row.createCell(5).setCellValue(p.getHeight()); else row.createCell(5).setCellValue("");
            if (p.getWeight() != null) row.createCell(6).setCellValue(p.getWeight()); else row.createCell(6).setCellValue("");
            if (p.getPptAmount() != null) row.createCell(7).setCellValue(p.getPptAmount()); else row.createCell(7).setCellValue("");
            row.createCell(8).setCellValue(nullSafe(p.getPolicyNumber()));
            row.createCell(9).setCellValue(nullSafe(p.getPolicyName()));
            if (p.getInstalmentDuration() != null) row.createCell(10).setCellValue(p.getInstalmentDuration()); else row.createCell(10).setCellValue("");
            if (p.getInstalmentAmount() != null) row.createCell(11).setCellValue(p.getInstalmentAmount()); else row.createCell(11).setCellValue("");
            if (p.getSumAssured() != null) row.createCell(12).setCellValue(p.getSumAssured()); else row.createCell(12).setCellValue("");
            row.createCell(13).setCellValue(nullSafe(p.getPolicyHolderEmail()));
            row.createCell(14).setCellValue(p.getNextInstallmentDate() == null ? "" : p.getNextInstallmentDate().format(DATE_FMT));

            try (FileOutputStream fos = new FileOutputStream(path.toFile())) {
                wb.write(fos);
            }
        }
    }

    public static synchronized void overwriteAllPolicies(Path path, List<Policy> policies) throws IOException {
        // Recreate workbook and write header + all rows (used when updating nextInstallmentDate)
        try (Workbook wb = new XSSFWorkbook()) {
            Sheet sheet = wb.createSheet("Policies");
            Row header = sheet.createRow(0);
            for (int i = 0; i < HEADERS.length; i++) {
                header.createCell(i).setCellValue(HEADERS[i]);
            }
            int r = 1;
            for (Policy p : policies) {
                Row row = sheet.createRow(r++);
                row.createCell(0).setCellValue(nullSafe(p.getPolicyHolderName()));
                row.createCell(1).setCellValue(p.getDateOfBirth() == null ? "" : p.getDateOfBirth().format(DATE_FMT));
                row.createCell(2).setCellValue(nullSafe(p.getAadharCardNumber()));
                row.createCell(3).setCellValue(nullSafe(p.getPanCardNumber()));
                row.createCell(4).setCellValue(nullSafe(p.getPhoneNumber()));
                if (p.getHeight() != null) row.createCell(5).setCellValue(p.getHeight()); else row.createCell(5).setCellValue("");
                if (p.getWeight() != null) row.createCell(6).setCellValue(p.getWeight()); else row.createCell(6).setCellValue("");
                if (p.getPptAmount() != null) row.createCell(7).setCellValue(p.getPptAmount()); else row.createCell(7).setCellValue("");

                row.createCell(8).setCellValue(nullSafe(p.getPolicyNumber()));
                row.createCell(9).setCellValue(nullSafe(p.getPolicyName()));
                if (p.getInstalmentDuration() != null) row.createCell(10).setCellValue(p.getInstalmentDuration()); else row.createCell(10).setCellValue("");
                if (p.getInstalmentAmount() != null) row.createCell(11).setCellValue(p.getInstalmentAmount()); else row.createCell(11).setCellValue("");
                if (p.getSumAssured() != null) row.createCell(12).setCellValue(p.getSumAssured()); else row.createCell(12).setCellValue("");
                row.createCell(13).setCellValue(nullSafe(p.getPolicyHolderEmail()));
                row.createCell(14).setCellValue(p.getNextInstallmentDate() == null ? "" : p.getNextInstallmentDate().format(DATE_FMT));
            }
            try (OutputStream os = Files.newOutputStream(path, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
                wb.write(os);
            }
        }
    }

//    public static synchronized List<Policy> readAllPolicies(Path path) throws IOException {
//        List<Policy> list = new ArrayList<>();
//        if (Files.notExists(path)) return list;
//        try (FileInputStream fis = new FileInputStream(path.toFile());
//             Workbook wb = new XSSFWorkbook(fis)) {
//            Sheet sheet = wb.getSheetAt(0);
//            int rows = sheet.getLastRowNum();
//            for (int i = 1; i <= rows; i++) {
//                Row r = sheet.getRow(i);
//                if (r == null) continue;
//                Policy p = new Policy();
//                p.setPolicyHolderName(getString(r,0));
//                String dob = getString(r,1);
//                if (!dob.isEmpty()) p.setDateOfBirth(LocalDate.parse(dob, DATE_FMT));
//                p.setAadharCardNumber(getString(r,2));
//                p.setPanCardNumber(getString(r,3));
//                p.setPhoneNumber(getString(r,4));
//                p.setHeight(getDoubleOrNull(r,5));
//                p.setWeight(getDoubleOrNull(r,6));
//                p.setPptAmount(getDoubleOrNull(r,7));
//                p.setPolicyNumber(getString(r,8));
//                p.setPolicyName(getString(r,9));
//                p.setInstalmentDuration(getIntOrNull(r,10));
//                p.setInstalmentAmount(getDoubleOrNull(r,11));
//                p.setSumAssured(getDoubleOrNull(r,12));
//                p.setPolicyHolderEmail(getString(r,13));
//                String next = getString(r,14);
//                if (!next.isEmpty()) {
//                    p.setNextInstallmentDate(LocalDate.parse(next, DATE_FMT));
//                }
//
//                list.add(p);
//            }
//        }
//        return list;
//    }


    public static synchronized List<Policy> readAllPolicies(Path path) throws IOException {

        List<Policy> list = new ArrayList<>();

        if (Files.notExists(path)) return list;

        try (FileInputStream fis = new FileInputStream(path.toFile());
             Workbook wb = new XSSFWorkbook(fis)) {

            Sheet sheet = wb.getSheetAt(0);
            int rows = sheet.getLastRowNum();

            for (int i = 1; i <= rows; i++) {

                Row r = sheet.getRow(i);
                if (r == null) continue;

                // ✅ Skip empty row
                if (r.getCell(8) == null || getString(r, 8).isEmpty()) continue;

                Policy p = new Policy();

                p.setPolicyHolderName(getString(r,0));

                String dob = getString(r,1);
                if (!dob.isEmpty())
                    p.setDateOfBirth(LocalDate.parse(dob));

                p.setAadharCardNumber(getString(r,2));
                p.setPanCardNumber(getString(r,3));
                p.setPhoneNumber(getString(r,4));

                p.setHeight(getDoubleOrNull(r,5));
                p.setWeight(getDoubleOrNull(r,6));
                p.setPptAmount(getDoubleOrNull(r,7));

                p.setPolicyNumber(getString(r,8));
                p.setPolicyName(getString(r,9));

                p.setInstalmentDuration(getIntOrNull(r,10));
                p.setInstalmentAmount(getDoubleOrNull(r,11));
                p.setSumAssured(getDoubleOrNull(r,12));

                p.setPolicyHolderEmail(getString(r,13));

                String next = getString(r,14);
                if (!next.isEmpty()) {
                    p.setNextInstallmentDate(LocalDate.parse(next));
                }

                list.add(p);
            }
        }
        return list;
    }

    private static String getString(Row r, int idx) {
        Cell c = r.getCell(idx);
        if (c == null) return "";
        return switch (c.getCellType()) {
            case STRING -> c.getStringCellValue();
            case NUMERIC -> {
                double d = c.getNumericCellValue();
                yield String.valueOf(d);
            }
            default -> "";
        };
    }

    private static Double getDoubleOrNull(Row r, int idx) {
        Cell c = r.getCell(idx);
        if (c == null) return null;
        if (c.getCellType() == CellType.NUMERIC) return c.getNumericCellValue();
        try { return Double.valueOf(c.getStringCellValue()); } catch (Exception e) { return null; }
    }

    private static Integer getIntOrNull(Row r, int idx) {
        Double d = getDoubleOrNull(r, idx);
        return d == null ? null : d.intValue();
    }

    private static String nullSafe(String s) { return s == null ? "" : s; }
}
