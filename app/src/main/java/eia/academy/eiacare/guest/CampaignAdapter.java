package eia.academy.eiacare.guest;

import static android.view.View.GONE;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import eia.academy.eiacare.R;
import eia.academy.eiacare.model.Campaign;

public class CampaignAdapter extends RecyclerView.Adapter<CampaignAdapter.CampaignViewHolder> {

    private List<Campaign> campaigns;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Campaign campaign);
        void onDeleteClick(Campaign campaign);
        void onEditClick(Campaign campaign);

    }

    public CampaignAdapter(List<Campaign> campaigns, OnItemClickListener listener) {
        this.campaigns = campaigns;
        this.listener = listener;
    }

    public void updateList(List<Campaign> newList) {
        this.campaigns = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CampaignViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_campaign, parent, false);

        ((View)view.findViewById(R.id.btnDelete)).setVisibility(GONE);
        ((View)view.findViewById(R.id.btnُEdit)).setVisibility(GONE);
        ((ImageView)view.findViewById(R.id.ivCampaignImage)).setVisibility(GONE);

        return new CampaignViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CampaignViewHolder holder, int position) {
        Campaign campaign = campaigns.get(position);
        holder.tvTitle.setText(campaign.getTitle());
        holder.tvTarget.setText("المستهدف: " + campaign.getTargetAmount() + " ج.م");
        holder.tvCollected.setText("تم جمع: " + campaign.getCollectedAmount() + " ج.م");
        int progress = (int) ((campaign.getCollectedAmount() / campaign.getTargetAmount()) * 100);
        holder.progressBar.setProgress(progress);
        holder.itemView.setOnClickListener(v -> listener.onItemClick(campaign));
        holder.btnDelete.setOnClickListener(v -> listener.onDeleteClick(campaign));
        holder.btnEdit.setOnClickListener(v -> listener.onEditClick(campaign));
    }

    @Override
    public int getItemCount() {
        return (campaigns != null && !campaigns.isEmpty()) ? campaigns.size() : 0;
    }

    public static class CampaignViewHolder extends RecyclerView.ViewHolder {
        ImageView ivCampaignImage;
        TextView tvTitle, tvTarget, tvCollected;
        ProgressBar progressBar;
        View btnDelete,btnEdit;

        public CampaignViewHolder(@NonNull View itemView) {
            super(itemView);
            ivCampaignImage = itemView.findViewById(R.id.ivCampaignImage);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvTarget = itemView.findViewById(R.id.tvTarget);
            tvCollected = itemView.findViewById(R.id.tvCollected);
            progressBar = itemView.findViewById(R.id.progressBar);
            btnDelete = itemView.findViewById(R.id.btnDelete);
            btnEdit = itemView.findViewById(R.id.btnُEdit);
        }
    }
}