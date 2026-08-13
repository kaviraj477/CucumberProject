Feature:Booking a bus by selecting boarding and droping points.
 Scenario: Booka a bus and select seat and enter boarding and droping points.
 
 Given Launch the application.
 When   click from Location
 And Enter To Location
 And   Select Onward date.
 And   Click on search buses.
 Then  Verify whether the available buses are displayed .


 

 When getting the buses list
 And getting the price list

 And   Select a bus (OR) view seats on the bus with higher rating.

 And   Select a seat on lower deck middle seat.
 And   Click on select boarding and dropping points.
 Then  Verify whether this option displays the list of boarding and dropping points available.
 When  Select required boarding and dropping points.
 And   Select boarding point and dropping points.
 And   Enter your contact and Email informations.
 And   Submit booking.