package com.example.campus_app.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.campus_app.R;
import com.example.campus_app.models.Item;

import java.util.ArrayList;

public class ItemAdapter extends RecyclerView.Adapter<ItemAdapter.ItemViewHolder> {

    // Data source
    private ArrayList<Item> itemList;

    // Constructor
    public ItemAdapter(ArrayList<Item> itemList) {
        this.itemList = itemList;
    }

    // ViewHolder: Holds references to item views
    public static class ItemViewHolder extends RecyclerView.ViewHolder {

        TextView tvItemEmoji, tvItemName;
        TextView tvItemDescription, tvItemStatus;

        public ItemViewHolder(@NonNull View itemView) {
            super(itemView);

            tvItemEmoji = itemView.findViewById(R.id.tvItemEmoji);
            tvItemName = itemView.findViewById(R.id.tvItemName);
            tvItemDescription = itemView.findViewById(R.id.tvItemDescription);
            tvItemStatus = itemView.findViewById(R.id.tvItemStatus);
        }
    }

    // Creates the item layout
    @NonNull
    @Override
    public ItemViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_lost_found, parent, false);

        return new ItemViewHolder(view);
    }

    // Binds data to the item views
    @Override
    public void onBindViewHolder(
            @NonNull ItemViewHolder holder, int position) {

        Item currentItem = itemList.get(position);

        holder.tvItemEmoji.setText(currentItem.getEmoji());
        holder.tvItemName.setText(currentItem.getItemName());

        holder.tvItemDescription.setText(
                currentItem.getDescription() + " • " +
                        currentItem.getLocation()
        );

        holder.tvItemStatus.setText(currentItem.getStatus());

        // Change status color dynamically
        if (currentItem.getStatus().equalsIgnoreCase("Found")) {

            holder.tvItemStatus.setBackgroundColor(
                    ContextCompat.getColor(
                            holder.itemView.getContext(),
                            R.color.status_found_bg
                    )
            );

            holder.tvItemStatus.setTextColor(
                    ContextCompat.getColor(
                            holder.itemView.getContext(),
                            R.color.status_found_text
                    )
            );

        } else {

            holder.tvItemStatus.setBackgroundColor(
                    ContextCompat.getColor(
                            holder.itemView.getContext(),
                            R.color.status_lost_bg
                    )
            );

            holder.tvItemStatus.setTextColor(
                    ContextCompat.getColor(
                            holder.itemView.getContext(),
                            R.color.status_lost_text
                    )
            );
        }

        // Floating Popup Menu on individual item click or long click
        View.OnClickListener showMenuListener = v -> {
            PopupMenu popup = new PopupMenu(v.getContext(), v);
            popup.getMenu().add(0, 1, 0, "Edit Item");
            popup.getMenu().add(0, 2, 0, "Delete Item");
            popup.getMenu().add(0, 3, 0, "View Details");

            popup.setOnMenuItemClickListener(item -> {
                int id = item.getItemId();
                if (id == 1) {
                    Toast.makeText(v.getContext(), "Edit: " + currentItem.getItemName(), Toast.LENGTH_SHORT).show();
                    return true;
                } else if (id == 2) {
                    Toast.makeText(v.getContext(), "Delete: " + currentItem.getItemName(), Toast.LENGTH_SHORT).show();
                    return true;
                } else if (id == 3) {
                    Toast.makeText(v.getContext(), "View Details: " + currentItem.getItemName(), Toast.LENGTH_SHORT).show();
                    return true;
                }
                return false;
            });

            popup.show();
        };

        holder.itemView.setOnClickListener(showMenuListener);
        holder.itemView.setOnLongClickListener(v -> {
            showMenuListener.onClick(v);
            return true;
        });
    }

    // Returns total number of items
    @Override
    public int getItemCount() {
        return itemList.size();
    }
}