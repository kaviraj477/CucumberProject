Feature: To test in using single date via pipeline

Background: Launching the websites commonly
Given open the website "https://www.redbus.in"

Scenario: performing test of sceraios with common stp


When enter from value via one dimensional list
|Koyambedu, Chennai|
|Tambaram, Chennai |
|Sholinganallur, Chennai|
|Egmore, Chennai|
And enter To value sp via one dimensional map
|Destination 1| Avr Roundana, Salem|
|Destination 2| Kondalampatti, Salem|
|Destination 3| Salem New Bus Stand, Salem|
|Destination 4| Seelanaickenpatti, Salem|
And enter date value sp
And Click on search buses sp
