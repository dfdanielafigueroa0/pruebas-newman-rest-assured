// run.js
const newman = require('newman');
require('dotenv').config();

newman.run({
  collection: require('./SuitePruebasAPIBook.postman_collection.json'),
  environment: {
    values: [
      { key: "base_Url", value: process.env.BASE_URL, enabled: true },
      { key: "api_prefix", value: process.env.API_PREFIX, enabled: true },
      { key: "books_base", value: process.env.BOOKS_BASE, enabled: true },
      { key: "accept", value: process.env.ACCEPT, enabled: true },
      { key: "content_type", value: process.env.CONTENT_TYPE, enabled: true }
    ]
  },
  reporters: ['cli', 'json', 'html']
}, function (err, summary) {
  if (err) { throw err; }
  console.log('Colección ejecutada. Resultados disponibles.');
});