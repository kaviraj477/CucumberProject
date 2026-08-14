@Feature2
Feature: To test booking a train ticket in File2 f[

Background: Launching the websites commonly
Given open the Train booking website in class2 "https://www.redbus.in"

@Scenario3 
Scenario Outline: performing test of sceraios with multiple data using multiple pipeline fp


When enter Train route from value in class2 "<From>" 
And enter Train route To value in class2 "<To>"  
And enter Train trip date in class2  "<Date>" 
And Click on search Train  in class2

Examples:

|    From               |    To              | Date |
#|Chennai Egmore         | New Delhi          | 3    |
#|MGR Chennai Central    | H Nizamuddin       | 2    |
#|Tambaram               |  Anand Vihar Trm   | 5    |
|Perambur               | Delhi S Rohilla    | 4    |   
