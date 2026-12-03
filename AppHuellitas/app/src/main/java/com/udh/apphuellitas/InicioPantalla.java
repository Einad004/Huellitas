
package com.udh.apphuellitas;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.udh.apphuellitas.model.AppDatabase;
import com.udh.apphuellitas.model.Mascota;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class InicioPantalla extends MenuActivity {
    private TextView txtBienvenida;
    private TextView txtEstadoMascotas;
    private LinearLayout contenedorMascotas;
    private AppDatabase db;
    private ExecutorService io = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        cargarContenido(R.layout.activity_inicio);

        txtBienvenida = findViewById(R.id.txtBienvenida);
        txtEstadoMascotas = findViewById(R.id.txtEstadoMascotas);
        contenedorMascotas = findViewById(R.id.contenedorMascotas);
        db = AppDatabase.getInstance(this);

        String usuario = getSharedPreferences(
                "HuellitasPrefs",
                MODE_PRIVATE
        ).getString("USUARIO", "");

        txtBienvenida.setText(
                "Bienvenido, " + usuario
        );
    }

    @Override
    protected void onResume() {
        super.onResume();

        String usuario = getSharedPreferences(
                "HuellitasPrefs",
                MODE_PRIVATE
        ).getString("USUARIO", "");

        cargarMascotas(usuario);
    }

    private void cargarMascotas(String usuario) {

        if (usuario.isEmpty()) {
            txtEstadoMascotas.setText(
                    "No hay un usuario activo."
            );
            return;
        }

        txtEstadoMascotas.setText(
                "Cargando mascotas..."
        );

        io.execute(() -> {

            try {

                List<Mascota> mascotas =
                        db.mascotaDao()
                                .listarPorUsuario(usuario);

                runOnUiThread(() -> {

                    contenedorMascotas.removeAllViews();

                    if (mascotas.isEmpty()) {

                        txtEstadoMascotas.setText(
                                "Todavía no tienes mascotas registradas."
                        );

                        return;
                    }

                    txtEstadoMascotas.setText(
                            "Mascotas registradas: " +
                                    mascotas.size()
                    );

                    for (Mascota mascota : mascotas) {

                        TextView item =
                                new TextView(this);

                        item.setText(
                                "🐾 " + mascota.getNombre() +
                                        "\nEspecie: " +
                                        mascota.getEspecie() +
                                        "\nRaza: " +
                                        mascota.getRaza()
                        );

                        item.setTextSize(17);

                        item.setPadding(
                                16, 20, 16, 20
                        );

                        contenedorMascotas.addView(item);
                    }
                });

            } catch (Exception e) {

                android.util.Log.e(
                        "HUELLITAS",
                        "Error al listar mascotas en Inicio",
                        e
                );

                runOnUiThread(() -> {

                    txtEstadoMascotas.setText(
                            "Error al cargar mascotas."
                    );
                });
            }
        });
    }

    @Override
    protected int obtenerItemActual() {
        return R.id.nav_inicio;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        io.shutdown();
    }
}
