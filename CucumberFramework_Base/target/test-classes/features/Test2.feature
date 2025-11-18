

Feature: Test2 feature

Background:
Given launch Para Website



  @SmokeTest
  Scenario Outline: Sample Para Contact form_<Iteration>
    And navigate to contact form
    Then enter the details "<Iteration>"
    Examples:
    |Iteration|
    |DT01|
    |DT02|
    |DT03|
    
  @SmokeTest
  Scenario: Sample Parasoft Featured section    
    And navigate to section Featured
    And select Automated Testing options
    
  #@SmokeTest1
  #Scenario Outline: Parasoft product tools_<Iteration>
    #When Parasoft products section is selected
    #And filter the products "<Iteration>"
    #Then select the product
    #
    #Examples:
    #|Iteration|
    #|DT01|
    #|DT02|
    #|DT03|    
   
