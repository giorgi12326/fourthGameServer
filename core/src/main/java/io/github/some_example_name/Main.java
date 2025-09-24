package io.github.some_example_name;

import com.badlogic.gdx.Game;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.stream.Stream;

public class Main extends Game {

    @Override
    public void create() {
        setScreen(new GameScreen(this));
    }
}
