Feature: write a review on TripAdvisor

  Scenario:Submit review for Club Mahindra
    Given User opens TripAdvisor site
    When User search for "Club Mahindra"
    And User click on first option
    And Click write review
    And User select 5 star rating
    And User enter the title and description
    Then User select submit the review