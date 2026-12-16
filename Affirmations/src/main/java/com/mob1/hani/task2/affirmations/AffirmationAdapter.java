package com.mob1.hani.task2.affirmations;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.mob1.hani.task2.affirmations.databinding.AffirmationItemBinding;

public class AffirmationAdapter extends RecyclerView.Adapter<AffirmationAdapter.AffirmationViewHolder> {
    private final int[] images = {
        R.drawable.image1, R.drawable.image2, R.drawable.image3, R.drawable.image4,
        R.drawable.image5, R.drawable.image6, R.drawable.image7, R.drawable.image8,
        R.drawable.image9, R.drawable.image10
    };
    private final int[] phrases = {
        R.string.a1, R.string.a2, R.string.a3, R.string.a4, R.string.a5,
        R.string.a6, R.string.a7, R.string.a8, R.string.a9, R.string.a10
    };

    @NonNull
    @Override
    public AffirmationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        AffirmationItemBinding itemBinding = AffirmationItemBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new AffirmationViewHolder(itemBinding);
    }

    @Override
    public void onBindViewHolder(@NonNull AffirmationViewHolder holder, int position) {
        holder.itemBinding.photo.setImageResource(images[position]);
        holder.itemBinding.affirmationText.setText(phrases[position]);
    }

    @Override
    public int getItemCount() {
        return phrases.length;
    }

    public static class AffirmationViewHolder extends RecyclerView.ViewHolder {
        final AffirmationItemBinding itemBinding;

        AffirmationViewHolder(AffirmationItemBinding itemBinding) {
            super(itemBinding.getRoot());
            this.itemBinding = itemBinding;
        }
    }
}
