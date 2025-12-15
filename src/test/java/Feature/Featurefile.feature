Feature: Swag lab application
Background:
  Given user is on login page
  And wait for 3 second
  When user enter username v "username"
  When user enter password  v "password"
  And wait for 3 second
  And user click on login button

  Scenario: SE1-login to the application with valid credentials
    Then validate with logo

    Scenario: SE2-User is on home page
      And user click on add to cart product
      And wait for 3 second
      And user click on buy now
      And wait for 3 second
      Then user is on cart page

Scenario: SE3-user fill the checkout infomation
  And user click on checkout button
  And wait for 3 second
  When user fill the first name
  And user fill the last name
  And wait for 3 second
  And user is on postal code
  Then user click on continue button
  And wait for 3 second
  And user click on finish button
  And check logo is prsesnt
