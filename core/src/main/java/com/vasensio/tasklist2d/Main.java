package com.vasensio.tasklist2d;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

public class Main extends ApplicationAdapter {
    private Stage stage;
    private Skin skin;

    // Elementos de la UI
    private TextField taskInput;
    private List<String> taskList;
    private Array<String> items; // Contenedor de los datos

    @Override
    public void create() {
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);
        skin = new Skin(Gdx.files.internal("skin/uiskin.json"));

        // 1. Inicializar la lista y sus datos
        items = new Array<>();
        taskList = new List<>(skin);
        taskList.setItems(items);

        // 2. Inicializar Input y Botón
        taskInput = new TextField("", skin);
        taskInput.setMessageText("Escribe una tarea...");

        TextButton addButton = new TextButton("ADD", skin);

        // 3. Lógica del botón
        addButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                String text = taskInput.getText().trim();
                if (!text.isEmpty()) {
                    items.add(text); // Añadimos al array
                    taskList.setItems(items); // Refrescamos la UI de la lista
                    taskInput.setText(""); // Limpiamos el input
                }
            }
        });

        // 4. Estructura con Table
        Table mainTable = new Table();
        mainTable.setFillParent(true); // La tabla ocupa toda la pantalla
        mainTable.pad(20); // Margen exterior

        // COLUMNA IZQUIERDA: Input y Botón
        Table leftTable = new Table();
        leftTable.add(taskInput).width(200).padBottom(10).row();
        leftTable.add(addButton).width(100);

        // COLUMNA DERECHA: Lista (dentro de un ScrollPane por si hay muchas tareas)
        ScrollPane scrollPane = new ScrollPane(taskList, skin);
        scrollPane.setFadeScrollBars(false);

        // Juntar todo en la tabla principal
        mainTable.add(leftTable).expandX().fillX();
        mainTable.add(scrollPane).expand().fill().padLeft(20);

        stage.addActor(mainTable);
    }

    @Override
    public void render() {
        Gdx.gl.glClearColor(0.2f, 0.2f, 0.2f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        stage.act(Gdx.graphics.getDeltaTime());
        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void dispose() {
        stage.dispose();
        skin.dispose();
    }
}
