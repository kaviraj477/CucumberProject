Feature: To test booking a train ticket

Background: Launching the websites commonly
Given open the Train booking website "https://www.redbus.in"

Scenario Outline: performing test of sceraios with multiple data using multiple pipeline


When enter Train route from value "<From>"
And enter Train route To value "<To>"
And enter Train trip date  "<Date>"
And Click on search Train 

Examples:

|    From               |    To                      | Date |
|Chennai Egmore    | New Delhi       | 3    |
|MGR Chennai Central      | H Nizamuddin      | 2    |
|Tambaram|  Anand Vihar Trm| 5    |
|Perambur        | Delhi S Rohilla   | 4    |   
