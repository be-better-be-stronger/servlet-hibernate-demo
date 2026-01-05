package com.demo.persistence;

import org.hibernate.Session;

public class HibernateSessionManager {
	
	private static final ThreadLocal<Session> TL = new ThreadLocal<>();

    private HibernateSessionManager() {}

    public static void bind(Session s) { TL.set(s); }
    public static Session get() { return TL.get(); }
    public static void unbind() { TL.remove(); }
    public static void clearCurrentSession() {
        Session s = get();
        if (s != null && s.isOpen()) {
            s.clear();
        }
    }
}
