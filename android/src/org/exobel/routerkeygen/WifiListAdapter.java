package org.exobel.routerkeygen;

import java.util.ArrayList;
import java.util.List;
import android.content.Context;
import android.net.wifi.WifiManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

public class WifiListAdapter extends BaseAdapter {
	private List<WifiNetwork> listNetworks; 
	private Context context; 
	public WifiListAdapter(List<WifiNetwork> list, Context context) {
		if ( list != null )
			this.listNetworks = list;
		else
			this.listNetworks = new ArrayList<WifiNetwork>();
        this.context = context;
    }
	
	public int getCount() {
		return listNetworks.size();
	}

	public Object getItem(int position) {
		return listNetworks.get(position);
	}

	public long getItemId(int position) {
		return listNetworks.get(position).hashCode();
	}

	public View getView(int position, View convertView, ViewGroup parent) {
		 ViewHolder holder;
		 WifiNetwork wifi = listNetworks.get(position);
		 int strenght = listNetworks.get(position).getLevel();
		 /*
		  * Performance optimization: ViewHolder pattern
		  * Reuses existing views and avoids frequent findViewById calls
		  * to ensure smooth scrolling in large lists.
		  */
		 if (convertView == null) {
			 convertView = LayoutInflater.from(context).inflate(R.layout.item_list_wifi, parent, false);
			 holder = new ViewHolder();
			 holder.ssid = (TextView) convertView.findViewById(R.id.wifiName);
			 holder.bssid = (TextView) convertView.findViewById(R.id.wifiMAC);
			 holder.icon = (ImageView) convertView.findViewById(R.id.icon);
			 holder.networkS = (ImageView) convertView.findViewById(R.id.strenght);
			 convertView.setTag(holder);
		 } else {
			 holder = (ViewHolder) convertView.getTag();
		 }
	 
	     holder.ssid.setText(wifi.ssid);
	     holder.bssid.setText(wifi.mac);
	     
	     if ( wifi.supported && !wifi.newThomson)
		 holder.icon.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_possible));
	     else
		 holder.icon.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_impossible));
	     
	     int pic = WifiManager.calculateSignalLevel(strenght, 4);
	     switch (pic){
		case 0: holder.networkS.setImageDrawable(context.getResources().
		    		 		getDrawable(R.drawable.ic_wifi_weak));
		     		break;
		case 1: holder.networkS.setImageDrawable(context.getResources().
	 						getDrawable(R.drawable.ic_wifi_medium));
	     			break;
		case 2: holder.networkS.setImageDrawable(context.getResources().
						getDrawable(R.drawable.ic_wifi_strong));
	     			break;
		case 3: holder.networkS.setImageDrawable(context.getResources().
					getDrawable(R.drawable.ic_wifi_verystrong));
     				break;
	     }
		return  convertView;
	}

	static class ViewHolder {
		TextView ssid;
		TextView bssid;
		ImageView icon;
		ImageView networkS;
	}
}
