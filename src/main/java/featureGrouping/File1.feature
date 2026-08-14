@Feature1
Feature: To test feature grouping function file1

Background: Launching the websites commonly
Given open the website in class1 "https://www.redbus.in"

@Scenario1
Scenario: performing test of sceraios with common stp


When enter from value via one dimensional list in class1 
#|Koyambedu, Chennai|
#|Tambaram, Chennai |
#|Sholinganallur, Chennai|
|Egmore, Chennai|
And enter To value sp via one dimensional map in class2
|Destination 1| Avr Roundana, Salem|
#Destination 2| Kondalampatti, Salem|
#|Destination 3| Salem New Bus Stand, Salem|
#|Destination 4| Seelanaickenpatti, Salem|
And enter date value in class1
And Click on search buses sp class1

@Scenario2
Scenario: performing test of sceraios with common stp2


When enter from value via one dimensional list in class1 
|Koyambedu, Chennai|
#|Tambaram, Chennai |
#|Sholinganallur, Chennai|
#|Egmore, Chennai|
And enter To value sp via one dimensional map in class2
|Destination 1| Avr Roundana, Salem|
#|Destination 2| Kondalampatti, Salem|
#|Destination 3| Salem New Bus Stand, Salem|
#|Destination 4| Seelanaickenpatti, Salem|
And enter date value in class1
And Click on search buses sp class1


