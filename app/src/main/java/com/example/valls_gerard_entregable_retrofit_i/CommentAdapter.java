package com.example.valls_gerard_entregable_retrofit_i;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class CommentAdapter extends RecyclerView.Adapter<CommentAdapter.CommentViewHolder> {

    private List<Comment> comments;

    public CommentAdapter(List<Comment> comments) {
        this.comments = comments;
    }

    @NonNull
    @Override
    public CommentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_comment, parent, false);
        return new CommentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CommentViewHolder holder, int position) {
        Comment c = comments.get(position);
        holder.tvCommentId.setText("Comentari #" + c.getId());
        holder.tvCommentName.setText(c.getName());
        holder.tvCommentEmail.setText(c.getEmail());
        holder.tvCommentBody.setText(c.getBody());
    }

    @Override
    public int getItemCount() {
        return comments != null ? comments.size() : 0;
    }

    static class CommentViewHolder extends RecyclerView.ViewHolder {
        TextView tvCommentId, tvCommentName, tvCommentEmail, tvCommentBody;

        public CommentViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCommentId    = itemView.findViewById(R.id.tvCommentId);
            tvCommentName  = itemView.findViewById(R.id.tvCommentName);
            tvCommentEmail = itemView.findViewById(R.id.tvCommentEmail);
            tvCommentBody  = itemView.findViewById(R.id.tvCommentBody);
        }
    }
}