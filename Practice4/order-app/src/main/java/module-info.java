module order.app {
    requires order.processing;
    requires order.storage;
    requires order.threads;
    requires javafaker;
    requires java.sql;
}
