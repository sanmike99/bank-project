db = db.getSiblingDB('mydb');

db.createCollection('users');
db.createCollection('accounts');
db.createCollection('transactions');

db.users.insertMany([
  {
    _id: '12345678A',
    dni: '12345678A',
    username: 'jdoe',
    password: 'hashedPassword123',
    email: 'jdoe@example.com',
    phone: '+34 600123456',
    address: 'Calle Mayor 10, Madrid',
    country: 'España'
  },
  {
    _id: '87654321B',
    dni: '87654321B',
    username: 'asmith',
    password: 'hashedPassword456',
    email: 'asmith@example.com',
    phone: '+34 611987654',
    address: 'Avenida Gran Vía 25, Barcelona',
    country: 'España'
  }
]);

db.accounts.insertMany([
  {
    _id: 'ES9121000418450200051332',
    iban: 'ES9121000418450200051332',
    dni: '12345678A',
    username: 'jdoe',
    holderName: 'John Doe',
    balance: 1500.75,
    currency: 'EUR'
  },
  {
    _id: 'ES7620770024003102575766',
    iban: 'ES7620770024003102575766',
    dni: '87654321B',
    username: 'asmith',
    holderName: 'Alice Smith',
    balance: 250.00,
    currency: 'EUR'
  }
]);

db.transactions.insertMany([
  {
    transactionCode: 'TRF-20251204-0001',
    ibanSource: 'ES9121000418450200051332',
    amount: 250.75,
    currency: 'EUR',
    transactionDate: '2025-12-04T15:37:00Z',
    description: 'Pago de nómina mensual',
    transactionType: 'TRANSFER',
    ibanDestination: 'ES7620770024003102575766'
  },
  {
    transactionCode: 'DEP-20251204-0002',
    ibanSource: 'ES9121000418450200051332',
    amount: 1000.00,
    currency: 'EUR',
    transactionDate: '2025-12-04T15:40:00Z',
    description: 'Depósito inicial en cuenta',
    transactionType: 'DEPOSIT',
  }
]);

