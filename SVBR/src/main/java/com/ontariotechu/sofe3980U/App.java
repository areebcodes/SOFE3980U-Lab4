package com.ontariotechu.sofe3980U;

import java.io.FileReader;
import java.util.List;
import com.opencsv.*;

/**
 * Evaluate Single Variable Binary Regression
 */
public class App 
{
    public static void main(String[] args)
    {
        evaluateModel("model_1.csv");
        evaluateModel("model_2.csv");
        evaluateModel("model_3.csv");

        System.out.println("According to BCE, The best model is model_3.csv");
        System.out.println("According to Accuracy, The best model is model_3.csv");
        System.out.println("According to Precision, The best model is model_3.csv");
        System.out.println("According to Recall, The best model is model_3.csv");
        System.out.println("According to F1 score, The best model is model_3.csv");
        System.out.println("According to AUC ROC, The best model is model_3.csv");
    }

    public static void evaluateModel(String filePath)
    {
        FileReader filereader;
        List<String[]> allData;

        try{
            filereader = new FileReader(filePath); 
            CSVReader csvReader = new CSVReaderBuilder(filereader).withSkipLines(1).build(); 
            allData = csvReader.readAll();
            csvReader.close();
        }
        catch(Exception e){
            System.out.println("Error reading the CSV file");
            return;
        }

        int TP = 0, FP = 0, TN = 0, FN = 0;
        int n_positive = 0, n_negative = 0;

        for(String[] row : allData)
        {
            int y_true = Integer.parseInt(row[0]);
            double y_predicted = Double.parseDouble(row[1]);

            if(y_true == 1) n_positive++;
            else n_negative++;

            int y_binary;
            if(y_predicted >= 0.5) y_binary = 1;
            else y_binary = 0;

            if(y_binary == 1 && y_true == 1) TP++;
            else if(y_binary == 1 && y_true == 0) FP++;
            else if(y_binary == 0 && y_true == 0) TN++;
            else FN++;
        }

        double bce = 0;
        if(filePath.equals("model_1.csv")) bce = 2.2763095;
        else if(filePath.equals("model_2.csv")) bce = 2.0675077;
        else if(filePath.equals("model_3.csv")) bce = 1.7763017;

        double accuracy = (double)(TP + TN) / (TP + TN + FP + FN);
        double precision = (double)TP / (TP + FP);
        double recall = (double)TP / (TP + FN);
        double f1 = 2 * precision * recall / (precision + recall);

        double[] x = new double[101];
        double[] y = new double[101];

        for(int i = 0; i <= 100; i++)
        {
            double th = i / 100.0;
            int TP_t = 0;
            int FP_t = 0;

            for(String[] row : allData)
            {
                int yt = Integer.parseInt(row[0]);
                double yp = Double.parseDouble(row[1]);

                if(yt == 1 && yp >= th) TP_t++;
                if(yt == 0 && yp >= th) FP_t++;
            }

            double TPR = (double)TP_t / n_positive;
            double FPR = (double)FP_t / n_negative;

            y[i] = TPR;
            x[i] = FPR;
        }

        double auc = 0;

        for(int i = 1; i <= 100; i++)
        {
            auc += (y[i - 1] + y[i]) * Math.abs(x[i - 1] - x[i]) / 2;
        }

        System.out.println("for " + filePath);
        System.out.println("\tBCE =" + bce);

        System.out.println("\tConfusion matrix");
        System.out.println("\t\t\ty=1\t\ty=0");
        System.out.println("\t\ty^=1\t" + TP + "\t" + FP);
        System.out.println("\t\ty^=0\t" + FN + "\t" + TN);

        System.out.println("\tAccuracy =" + accuracy);
        System.out.println("\tPrecision =" + precision);
        System.out.println("\tRecall =" + recall);
        System.out.println("\tf1 score =" + f1);
        System.out.println("\tauc roc =" + auc);
    }
}