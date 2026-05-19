Feature: Contact data retrieval for microservices

  @contacts
  Scenario Outline: Retrieve <service> service contact data (prod values)
    When a GET request is sent to retrieve <service> contact-data
    Then the contact-data response status is 200 and contains expected structure
    And the contact-data fields are:
      | message   | name   | email   |
      | <message> | <name> | <email> |
    And the contact-data phones are:
      | <phone0> | <phone1> | <phone2> |

    Examples:
      | service    | message                     | name             | email                | phone0     | phone1     | phone2     |
      | profile    | Welcome to Kibit profile    | Kibit profile    | support@kibit.edu.ua | 1234567890 | 0987612345 | 1234512345 |
      | score      | Welcome to Kibit score      | Kibit score      | support@kibit.edu.ua | 1234567890 | 0987612345 | 1234512345 |
      | assessment | Welcome to Kibit assessment | Kibit assessment | support@kibit.edu.ua | 1234567890 | 0987612345 | 1234512345 |