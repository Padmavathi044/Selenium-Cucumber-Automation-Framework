package reports;

import com.aventstack.extentreports.ExtentReports;

public class ReportManager {

    private static final ExtentReports extent = ExtentManager.getExtent();

    private ReportManager() {
    }

    public static ExtentReports getReport() {

        return extent;

    }
}