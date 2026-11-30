const { defineConfig } = require('@playwright/test');

const baseURL = 'http://127.0.0.1:18080';

module.exports = defineConfig({
  testDir: './e2e',
  use: {
    baseURL,
    channel: process.env.PLAYWRIGHT_CHANNEL || undefined
  },
  webServer: {
    command: 'java -jar catalogo/target/catalogo-1.0.0.jar --server.address=127.0.0.1 --server.port=18080',
    url: baseURL + '/actuator/health',
    timeout: 60_000
  }
});
