package com.example.ep_andreromero_unidad4_20_11_25;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.List;

public class EmpresaAdapter extends ArrayAdapter<Empresa> {

    public EmpresaAdapter(Context context, List<Empresa> empresas) {
        super (context,0,empresas);
    }

    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_empresa, parent, false);
        }

        Empresa empresa = getItem(position);

        TextView nombreEmpresa = convertView.findViewById(R.id.tvNombre);
        TextView Telefono = convertView.findViewById(R.id.tvTelefono);
        TextView Domicilio = convertView.findViewById(R.id.tvDomicilio);
        TextView Observaciones = convertView.findViewById(R.id.tvObs);
        TextView Contacto = convertView.findViewById(R.id.tvContacto);
        TextView Abreviatura = convertView.findViewById(R.id.tvAbreviatura);



        nombreEmpresa.setText(empresa.getNombre());
        Telefono.setText("Telefono: " + empresa.getTelefono());
        Domicilio.setText("Domicilio: " + empresa.getDomicilio());
        Observaciones.setText("Observaciones: " + empresa.getObservaciones());
        Contacto.setText("Contacto: " + empresa.getContacto());
        Abreviatura.setText("Abreviatura:: " + empresa.getAbreviatura());

        return convertView;
    }
}
