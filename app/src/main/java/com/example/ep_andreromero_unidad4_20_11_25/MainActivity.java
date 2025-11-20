package com.example.ep_andreromero_unidad4_20_11_25;

import android.os.Bundle;
import android.os.StrictMode;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView listViewEmpresas;
    ArrayList<Empresa> empresas = new ArrayList<>();
    String apiUrl = "http://apijobs.somee.com/api/Empresas";
    EditText txtEmpresa,txtTelefono,txtDomicilio,txtObs,txtContacto,txtAbreviatura;
    Button btnAgregar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().permitAll().build());

        listViewEmpresas = findViewById(R.id.lvEmpresas);
        txtEmpresa = findViewById(R.id.txtEmpresa);
        txtTelefono = findViewById(R.id.txtTelefono);
        txtDomicilio = findViewById(R.id.txtDomicilio);
        txtObs = findViewById(R.id.txtObs);
        txtContacto = findViewById(R.id.txtContacto);
        txtAbreviatura = findViewById(R.id.txtAbreviatura);
        btnAgregar = findViewById(R.id.btnAgregar);

        cargarProductos();

        btnAgregar.setOnClickListener(v -> AgregarProducto());
    }

    private void cargarProductos(){
        try {
            URL url = new URL(apiUrl);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(con.getInputStream()));
            StringBuilder respuesta = new StringBuilder();
            String linea;
            while ((linea = reader.readLine()) != null) {
                respuesta.append(linea);
            }

            JSONArray jsonArray = new JSONArray(respuesta.toString());

            for(int i=0; i < jsonArray.length(); i++){

                JSONObject obj = jsonArray.getJSONObject(i);
                Empresa p = new Empresa();

                p.setIdEmpresa(obj.optInt("IdEmpresa"));
                p.setNombre(obj.optString("Nombre",""));
                p.setTelefono(obj.optString("Telefonos",""));
                p.setDomicilio(obj.optString("Domicilio",""));
                p.setObservaciones(obj.optString("Observaciones",""));
                p.setContacto(obj.optString("Contacto",""));
                p.setAbreviatura(obj.optString("Abreviatura",""));

                empresas.add(p);
            }
            EmpresaAdapter adapter = new EmpresaAdapter(this,empresas);
            listViewEmpresas.setAdapter(adapter);
        } catch (Exception e){
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
            e.printStackTrace();
        }
    }


    private void AgregarProducto(){
        try {
            URL url = new URL(apiUrl);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("POST");
            con.setRequestProperty("Content-Type", "application/json; charset=utf-8");
            con.setDoOutput(true);

            JSONObject nuevo = new JSONObject();
            nuevo.put("Nombre",txtEmpresa.getText().toString());
            nuevo.put("Telefonos",txtTelefono.getText().toString());
            nuevo.put("Domicilio",txtDomicilio.getText().toString());
            nuevo.put("Observaciones",txtObs.getText().toString());
            nuevo.put("Contacto",txtContacto.getText().toString());
            nuevo.put("Abreviatura",txtAbreviatura.getText().toString());

            con.getOutputStream().write(nuevo.toString().getBytes());

            int respuesta = con.getResponseCode();
            if (respuesta == HttpURLConnection.HTTP_CREATED || respuesta == HttpURLConnection.HTTP_OK) {
                Toast.makeText(this, "Producto agregado", Toast.LENGTH_LONG).show();

                txtEmpresa.setText("");
                txtTelefono.setText("");
                txtDomicilio.setText("");
                txtObs.setText("");
                txtContacto.setText("");
                txtAbreviatura.setText("");

                empresas.clear();
                cargarProductos();

            } else {
                Toast.makeText(this, "Error al agregar:" + respuesta, Toast.LENGTH_LONG).show();
            }
        }catch (Exception e){}
    }


}