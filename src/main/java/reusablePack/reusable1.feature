Feature: To test bus ticket booking for reusable class demo


Scenario: performing test of reusable class

Given open the driver 
When open the website reusable "https://www.redbus.in"
When enter from value via one dimensional list reusable
|Koyambedu, Chennai|
|Tambaram, Chennai |
|Sholinganallur, Chennai|
|Egmore, Chennai|
And enter To value sp via one dimensional map reusable
|Destination 1| Avr Roundana, Salem|
|Destination 2| Kondalampatti, Salem|
|Destination 3| Salem New Bus Stand, Salem|
|Destination 4| Seelanaickenpatti, Salem|
And enter date value sp reusable
And Click on search buses sp reusable
And The available buses are 
And The prices are 