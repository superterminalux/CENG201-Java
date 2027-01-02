module com.superterminalux.tradingjournal {
    requires javafx.controls;
    requires javafx.fxml;

    requires java.sql;



    opens com.superterminalux.tradingjournal to javafx.fxml;
    exports com.superterminalux.tradingjournal;
}