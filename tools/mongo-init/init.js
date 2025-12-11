db = db.getSiblingDB('mydb');

db.createCollection('accounts');

db.accountssssss.insertMany([
  {name: 'Sergio de la Bella', currency: 'euro'},
  {name: 'Sergio Peinado', currency: 'euro'}
]);
