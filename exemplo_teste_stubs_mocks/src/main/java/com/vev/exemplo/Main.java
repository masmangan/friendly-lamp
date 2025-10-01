package com.vev.exemplo;

public class Main {
    public static void main(String[] args) {
        System.out.println("Conectando com banco de dados...");
        DatabaseConnection databaseConnection = new DatabaseConnection();
        databaseConnection.resetDatabase();
        System.out.println("Cadastrando dados...");
        IssuedInvoices issuedInvoices = new IssuedInvoicesImpl(databaseConnection);
        issuedInvoices.save(new Invoice("Mauricio", 20));
        issuedInvoices.save(new Invoice("Steve", 99));
        issuedInvoices.save(new Invoice("Frank", 100));
        System.out.println("Realizando consulta...");
        InvoiceFilter invoiceFilter = new InvoiceFilter(issuedInvoices);
        var lowinvoices = invoiceFilter.lowValueInvoices();
        lowinvoices.forEach(System.out::println);
        System.out.println("Pronto!");
    }
}
