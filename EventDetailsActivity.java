package com.example.campusevents;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class EventDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_event_details);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // TODO 8: Receive the three Intent extras.
        Intent intent = getIntent();

        String title = intent.getStringExtra(IntentKeys.TITLE);
        int seats = intent.getIntExtra(IntentKeys.SEATS, -1);
        String venue = intent.getStringExtra(IntentKeys.VENUE);

        // TODO 9: Display the values or fallback messages.
        TextView eventTitle = findViewById(R.id.eventTitle);
        TextView seatCount = findViewById(R.id.seatCount);
        TextView venueText = findViewById(R.id.venueText);

        if (title == null || title.trim().isEmpty()) {
            eventTitle.setText("Untitled event");
        } else {
            eventTitle.setText(title);
        }

        if (seats < 0) {
            seatCount.setText("Seats unavailable");
        } else {
            seatCount.setText("Seats: " + seats);
        }

        if (venue == null || venue.trim().isEmpty()) {
            venueText.setText("Venue unavailable");
        } else {
            venueText.setText(venue);
        }

        // TODO 10: Enable Maps only when the venue is available.
        findViewById(R.id.openMap).setEnabled(
                venue != null && !venue.trim().isEmpty()
        );

        // TODO 11: Open a map app using an implicit Intent.
        findViewById(R.id.openMap).setOnClickListener(v -> {

            Uri location = Uri.parse("geo:0,0?q=" + Uri.encode(venue));
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, location);

            try {
                startActivity(mapIntent);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(this, "No map app available.",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
