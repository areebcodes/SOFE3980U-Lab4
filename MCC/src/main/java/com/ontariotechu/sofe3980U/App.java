package com.ontariotechu.sofe3980U;

import java.io.FileReader; 
import java.util.List;
import com.opencsv.*;

/**
 * Evaluate Single Variable Continuous Regression
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        String filePath="model.csv";
        FileReader filereader;
        List<String[]> allData;
        try{
            filereader = new FileReader(filePath); 
            CSVReader csvReader = new CSVReaderBuilder(filereader).withSkipLines(1).build(); 
            allData = csvReader.readAll();
        }
        catch(Exception e){
            System.out.println( "Error reading the CSV file" );
            return;
        }

        double CE = 0.0;
        int[][] confusion = new int[5][5];

        float[] y_predicted=new float[5];

        for (String[] row : allData) { 
            int y_true=Integer.parseInt(row[0]);

            for(int i=0;i<5;i++){
                y_predicted[i]=Float.parseFloat(row[i+1]);
            }

            // Cross Entropy calculation
            double probTrue = y_predicted[y_true-1];
            CE += -Math.log(probTrue);

            // Find predicted class (highest probability)
            int y_hat = 1;
            float maxProb = y_predicted[0];

            for(int i=1;i<5;i++){
                if(y_predicted[i] > maxProb){
                    maxProb = y_predicted[i];
                    y_hat = i+1;
                }
            }

            // Update confusion matrix
            confusion[y_hat-1][y_true-1]++;
        }

        CE = CE / allData.size();

        System.out.println("CE =" + CE);
        System.out.println("Confusion matrix");

        System.out.println("\t\ty=1\t\ty=2\t\ty=3\t\ty=4\t\ty=5");

        for(int i=0;i<5;i++){
            System.out.print("\ty^="+(i+1));
            for(int j=0;j<5;j++){
                System.out.print("\t"+confusion[i][j]);
            }
            System.out.println();
        }
    }
}