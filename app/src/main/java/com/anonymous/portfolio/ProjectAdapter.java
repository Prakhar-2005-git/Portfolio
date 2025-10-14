package com.anonymous.portfolio;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/** @noinspection ClassEscapesDefinedScope, DataFlowIssue */
public class ProjectAdapter extends RecyclerView.Adapter<ProjectAdapter.ProjectViewHolder> {
    private final Project[] projects;
    public ProjectAdapter(Project[] projects){
        this.projects = projects;
    }


    @Override
    public int getItemCount() {
        return projects.length;
    }

    @NonNull
    @Override
    public ProjectViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_projects, parent, false);
        return new ProjectViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProjectViewHolder holder, int position) {
        holder.bind(projects[position]);
    }
    static class ProjectViewHolder extends RecyclerView.ViewHolder{
        ImageView appImage;
        TextView appTittle;
        TextView appDescription;
        public ProjectViewHolder(@NonNull View itemView) {
            super(itemView);
            appTittle = itemView.findViewById(R.id.text_view_project_tittle);
            appDescription = itemView.findViewById(R.id.text_view_project_description);
            appImage = itemView.findViewById(R.id.image_view_project_image);
        }
        public void bind(Project project) {
            appImage.setImageResource(project.image);
            appTittle.setText(project.name);
            appDescription.setText(project.description);
        }
    }

}
