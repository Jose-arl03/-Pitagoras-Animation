package upvictoria.pm_mayo_agosto_2025.iti_271421.pi1u2.alonso_cepeda;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

public class MainActivity extends Activity {

    private PitagorasAnimationView animationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Crear el layout principal
        LinearLayout mainLayout = new LinearLayout(this);
        mainLayout.setOrientation(LinearLayout.VERTICAL);
        mainLayout.setBackgroundColor(0xFFF5F5F5);

        // Crear la vista de animación
        animationView = new PitagorasAnimationView(this);
        LinearLayout.LayoutParams animationParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f);
        animationView.setLayoutParams(animationParams);

        // Crear botones de control
        LinearLayout buttonLayout = new LinearLayout(this);
        buttonLayout.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout.LayoutParams buttonLayoutParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        buttonLayoutParams.setMargins(20, 20, 20, 20);
        buttonLayout.setLayoutParams(buttonLayoutParams);

        Button pauseButton = new Button(this);
        pauseButton.setText("Pausar");
        pauseButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                animationView.pauseAnimation();
            }
        });

        Button resumeButton = new Button(this);
        resumeButton.setText("Reanudar");
        resumeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                animationView.resumeAnimation();
            }
        });

        Button restartButton = new Button(this);
        restartButton.setText("Reiniciar");
        restartButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                animationView.restartAnimation();
            }
        });

        // Configurar parámetros de los botones
        LinearLayout.LayoutParams buttonParams = new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        buttonParams.setMargins(10, 0, 10, 0);

        pauseButton.setLayoutParams(buttonParams);
        resumeButton.setLayoutParams(buttonParams);
        restartButton.setLayoutParams(buttonParams);

        // Agregar botones al layout
        buttonLayout.addView(pauseButton);
        buttonLayout.addView(resumeButton);
        buttonLayout.addView(restartButton);

        // Agregar vistas al layout principal
        mainLayout.addView(animationView);
        mainLayout.addView(buttonLayout);

        setContentView(mainLayout);
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (animationView != null) {
            animationView.pauseAnimation();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (animationView != null) {
            animationView.resumeAnimation();
        }
    }
}