package tests.Reuse;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExcelFileManger {
    private XSSFWorkbook workbook;
    private Sheet sheet;

    public ExcelFileManger(String filePath, String sheetName) {
        try {
            FileInputStream fileInputStream = new FileInputStream(filePath);
            workbook = new XSSFWorkbook(fileInputStream);
            sheet = workbook.getSheet(sheetName);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ExcelFileManger(String filePath, int sheetIndex) {
        try {
            FileInputStream fileInputStream = new FileInputStream(filePath);
            workbook = new XSSFWorkbook(fileInputStream);
            sheet = workbook.getSheetAt(sheetIndex);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getRowCount() {
        return sheet.getPhysicalNumberOfRows();
    }

    public int getCoulmnCount() {
        return sheet.getRow(0).getPhysicalNumberOfCells();
    }

    public void ChangeSheet(int sheetIndex) {
        sheet = workbook.getSheetAt(sheetIndex);
    }

    public String getSpecicicCellData(int rowNumber, int coulmnNumber) {
        try {
            Cell cell = sheet.getRow(rowNumber).getCell(coulmnNumber);
            DataFormatter dataFormater = new DataFormatter();
            return dataFormater.formatCellValue(cell);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<String[]> getRows() {
        List<String[]> data = new ArrayList<>();
        for (int i = 1; i < getRowCount(); i++) {
            String[] rowdata = new String[getCoulmnCount()];
            for (int j = 0; j < rowdata.length; j++) {
                rowdata[j] = getSpecicicCellData(i, j);
            }
            data.add(rowdata);
        }
        return data;
    }

    public List<String> getHeaderNames() {
        List<String> headerName = new ArrayList<>();
        try {
            for (int i = 0; i < getCoulmnCount(); i++) {
                headerName.add(getSpecicicCellData(0, i));
            }
            return headerName;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public Map<String, List<String>> getCoulmnData() {
        HashMap<String, List<String>> Coulmndata = new HashMap<>();
        List<String> headers = getHeaderNames();
        try {
            for (int i = 0; i < getCoulmnCount(); i++) {
                List<String> data = new ArrayList<>();
                for (int j = 1; j < getRowCount(); j++) {
                    data.add(getSpecicicCellData(j, i));
                }
                Coulmndata.put(headers.get(i), data);
            }
            return Coulmndata;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public Map<String, String> getRowData(int rowNumber) {
        Map<String, String> rowData = new HashMap<>();

        try {
            for (int i = 0; i < getCoulmnCount(); i++) {
                String header = getSpecicicCellData(0, i);
                String value = getSpecicicCellData(rowNumber, i);
                rowData.put(header, value);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return rowData;
    }
    public List<Map<String, String>> getAllRowsData() {

        List<Map<String, String>> allRows = new ArrayList<>();

        for (int row = 1; row < getRowCount(); row++) {

            Map<String, String> rowData = new HashMap<>();

            for (int col = 0; col < getCoulmnCount(); col++) {

                String header = getSpecicicCellData(0, col);
                String value = getSpecicicCellData(row, col);

                rowData.put(header, value);
            }

            allRows.add(rowData);
        }

        return allRows;
    }

    public Map<String, String> getRowByTestCase(String testCaseName) {

        List<Map<String, String>> rows = getAllRowsData();

        for (Map<String, String> row : rows) {
            if (row.get("TestCase").equalsIgnoreCase(testCaseName)) {
                return row;
            }
        }
        return null;
    }
}