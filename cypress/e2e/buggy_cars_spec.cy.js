describe("Buggy Cars Rating - Cypress E2E Scenario", () => {
  it("Navigates from Home to Overall Rating, opens a model, and verifies unauthenticated vote prompt", () => {
    cy.visit("/");
    cy.title().should("eq", "Buggy Cars Rating");

    // Verify main dashboard cards load
    cy.contains("h2", "Popular Make").should("be.visible");
    cy.contains("h2", "Popular Model").should("be.visible");
    cy.contains("h2", "Overall Rating").should("be.visible");

    // Navigate to Overall Rating
    cy.get('a[href="/overall"]').click();
    cy.url().should("include", "/overall");

    // Verify table rows load and open the first car model
    cy.get("table.cars tbody tr").should("have.length.greaterThan", 0);
    cy.get('table.cars tbody tr:first-child td a[href*="/model/"]').first().click();

    // Verify model details and unauthenticated vote message
    cy.url().should("include", "/model/");
    cy.contains("h4", "Votes:").should("be.visible");
    cy.contains("p.card-text", "You need to be logged in to vote.").should("be.visible");
  });
});
