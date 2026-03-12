package com.bozify.util;

public class QueryUtil {
	public static final String CHECK_LOGIN = "SELECT * FROM users WHERE username = ? AND password = ?";
	// Yeh ek SQL query hai jismein:
	// SELECT * --> Fetch all columns (like username, password, email, etc).
	// FROM users --> From the table named "users".
	// WHERE username = ? AND password = ? -->
	// but sirf wohi row(s) lao jiske username ka value match ho first waale "?" aur password match ho second waale "?" se.
	
	public static final String ADD_USER = "INSERT INTO users (username, email, password) VALUES (?, ?, ?)";
	
	public static final String GET_SONG_DETAILS = "SELECT song_name, artist_name, artist_description FROM songs;";
}
