Feature: To test multiple scenarios having same step

Background: Launching the websites commonly
Given open the website mpl "https://www.redbus.in"

Scenario Outline: performing test of sceraios with multiple data using multiple pipeline


When enter from value mppl "<From>"
And enter To value mpl "<To>"
And enter date value mpl "<Date>"
And Click on search buses mpl

Examples:

|    From               |    To                      | Date |
|Koyambedu, Chennai     | Avr Roundana, Salem        | 3    |
|Tambaram, Chennai      | Kondalampatti, Salem       | 2    |
|Sholinganallur, Chennai|  Salem New Bus Stand, Salem| 5    |
|Egmore, Chennai        | Seelanaickenpatti, Salem   | 4    |   
