package player;

import model.SecretCode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import static model.SecretCode.generateRandomCode;

public abstract class AiPlayer extends Player{
    private SecretCode secretCode;
    public AiPlayer(String name) {
        super(name);
    }

    @Override
    protected void setupCode() {
        this.secretCode = generateRandomCode();
    }


}
