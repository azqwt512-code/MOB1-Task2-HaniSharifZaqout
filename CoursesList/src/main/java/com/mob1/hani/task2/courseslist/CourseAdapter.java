package com.mob1.hani.task2.courseslist;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.mob1.hani.task2.courseslist.databinding.CourseItemBinding;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {
    private final Course[] courses = {
        
        new Course(R.string.architecture, R.drawable.architecture, 58),
        new Course(R.string.automotive, R.drawable.automotive, 30),
        new Course(R.string.biology, R.drawable.biology, 90),
        new Course(R.string.crafts, R.drawable.crafts, 121),
        new Course(R.string.business, R.drawable.business, 78),
        new Course(R.string.culinary, R.drawable.culinary, 118),
        new Course(R.string.design, R.drawable.design, 423),
        new Course(R.string.ecology, R.drawable.ecology, 28),
        new Course(R.string.engineering, R.drawable.engineering, 67),
        new Course(R.string.fashion, R.drawable.fashion, 92),
        new Course(R.string.finance, R.drawable.finance, 100),
        new Course(R.string.film, R.drawable.film, 165),
        new Course(R.string.gaming, R.drawable.gaming, 37),
        new Course(R.string.geology, R.drawable.geology, 290),
        new Course(R.string.drawing, R.drawable.drawing, 326),
        new Course(R.string.history, R.drawable.history, 189),
        new Course(R.string.journalism, R.drawable.journalism, 96),
        new Course(R.string.law, R.drawable.law, 58),
        new Course(R.string.lifestyle, R.drawable.lifestyle, 305),
        new Course(R.string.music, R.drawable.music, 212),
        new Course(R.string.painting, R.drawable.painting, 172),
        new Course(R.string.photography, R.drawable.photography, 321),
        new Course(R.string.physics, R.drawable.physics, 41),
        new Course(R.string.tech, R.drawable.tech, 118)
    };

    @NonNull
    @Override
    public CourseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        CourseItemBinding itemBinding = CourseItemBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new CourseViewHolder(itemBinding);
    }

    @Override
    public void onBindViewHolder(@NonNull CourseViewHolder holder, int position) {
        Course course = courses[position];
        Context context = holder.itemView.getContext();
        holder.itemBinding.courseTitle.setText(course.name);
        holder.itemBinding.courseImage.setImageResource(course.image);
        holder.itemBinding.courseCount.setText(context.getString(R.string.item_count, course.count));
        holder.itemBinding.courseCount.setContentDescription(
                context.getString(R.string.item_count_accessible, course.count));
    }

    @Override
    public int getItemCount() {
        return courses.length;
    }

    private static class Course {
        final int name;
        final int image;
        final int count;

        Course(int name, int image, int count) {
            this.name = name;
            this.image = image;
            this.count = count;
        }
    }

    public static class CourseViewHolder extends RecyclerView.ViewHolder {
        final CourseItemBinding itemBinding;

        CourseViewHolder(CourseItemBinding itemBinding) {
            super(itemBinding.getRoot());
            this.itemBinding = itemBinding;
        }
    }
}
