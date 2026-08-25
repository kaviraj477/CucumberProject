Feature: To test bus ticket booking for page object demo


Scenario: performing test of POM

Given open the driver POM
When open the website POM "https://www.redbus.in"
When enter from value via one dimensional list POM
|Koyambedu, Chennai|
|Tambaram, Chennai |
|Sholinganallur, Chennai|
|Egmore, Chennai|
And enter To value sp via one dimensional map POM
|Destination 1| Avr Roundana, Salem|
|Destination 2| Kondalampatti, Salem|
|Destination 3| Salem New Bus Stand, Salem|
|Destination 4| Seelanaickenpatti, Salem|
And enter date value POM
And Click on search buses POM
And The available buses are POM
And The prices are POM