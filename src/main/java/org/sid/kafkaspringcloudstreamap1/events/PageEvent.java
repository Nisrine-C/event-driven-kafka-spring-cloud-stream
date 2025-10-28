package org.sid.kafkaspringcloudstreamap1.events;


import java.util.Date;

public record PageEvent(String name, String user, Date datee, long duration) {
}
