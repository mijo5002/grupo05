module game.tresraya {
    requires javafx.controls;
    requires javafx.fxml;

    exports game.tresraya;
    exports game.tresraya.Controllers;
    exports game.tresraya.Model;
    exports game.tresraya.Model.Actors;
    exports game.tresraya.Model.Board;
    exports game.tresraya.Model.Symbols;
    exports game.tresraya.Model.Utilities;

    opens game.tresraya.views to javafx.fxml;
    opens game.tresraya.Controllers to javafx.fxml;
}