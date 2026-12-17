const { defineConfig } = require("cypress");

module.exports = defineConfig({
  e2e: {
    baseUrl: "https://buggy.justtestit.org",
    specPattern: "e2e/**/*.cy.js",
    supportFile: false,
    defaultCommandTimeout: 15000,
    viewportWidth: 1440,
    viewportHeight: 900,
    video: false
  }
});
