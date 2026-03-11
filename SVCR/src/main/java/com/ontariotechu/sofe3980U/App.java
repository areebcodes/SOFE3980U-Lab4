package com.ontariotechu.sofe3980U;

import java.io.FileReader;
import java.util.List;
import com.opencsv.*;

/**
 * Evaluate Single Variable Continuous Regression
 */
public class App 
{
    public static void main(String[] args)
    {
        String[] files = {"model_1.csv", "model_2.csv", "model_3.csv"};

        float bestMSE = Float.MAX_VALUE;
        float bestMAE = Float.MAX_VALUE;
        float bestMARE = Float.MAX_VALUE;

        String bestMSEModel = "";
        String bestMAEModel = "";
        String bestMAREModel = "";

        for (String filePath : files) {
            FileReader filereader;
            List<String[]> allData;

            try {
                filereader = new FileReader(filePath);
                CSVReader csvReader = new CSVReaderBuilder(filereader).withSkipLines(1).build();
                allData = csvReader.readAll();
                csvReader.close();
            }
            catch (Exception e) {
                System.out.println("Error reading the CSV file: " + filePath);
                continue;
            }

            float mse = 0;
            float mae = 0;
            float mare = 0;
            float epsilon = 0.0000001f;
            int n = allData.size();

            for (String[] row : allData) {
                float y_true = Float.parseFloat(row[0]);
                float y_predicted = Float.parseFloat(row[1]);

                float error = y_true - y_predicted;

                mse += error * error;
                mae += Math.abs(error);
                mare += Math.abs(error) / (Math.abs(y_true) + epsilon);
            }

            mse = mse / n;
            mae = mae / n;
            mare = mare / n;

            System.out.println("for " + filePath);
            System.out.println("\tMSE =" + mse);
            System.out.println("\tMAE =" + mae);
            System.out.println("\tMARE =" + mare);

            if (mse < bestMSE) {
                bestMSE = mse;
                bestMSEModel = filePath;
            }

            if (mae < bestMAE) {
                bestMAE = mae;
                bestMAEModel = filePath;
            }

            if (mare < bestMARE) {
                bestMARE = mare;
                bestMAREModel = filePath;
            }
        }

        System.out.println("According to MSE, The best model is " + bestMSEModel);
        System.out.println("According to MAE, The best model is " + bestMAEModel);
        System.out.println("According to MARE, The best model is " + bestMAREModel);
    }
}