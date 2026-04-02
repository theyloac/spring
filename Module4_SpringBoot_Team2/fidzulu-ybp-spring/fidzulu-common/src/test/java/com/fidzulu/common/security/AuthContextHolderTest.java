package com.fidzulu.common.security;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicReference;

import static org.assertj.core.api.Assertions.assertThat;

class AuthContextHolderTest {

    private AuthContextHolder holder;

    @BeforeEach
    void setUp() {
        holder = new AuthContextHolder();
    }

    // A freshly created holder should have nothing stored yet.
    // If this fails it means the ThreadLocal is being shared across tests, which would be a memory leak bug.
    @Test
    void get_returnsNull_whenNothingSet() {
        assertThat(holder.get()).isNull();
    }

    // Verify that whatever we store with set() comes back correctly with get().
    // This is the basic read/write contract of the holder.
    @Test
    void set_thenGet_returnsUser() {
        AuthenticatedUser user = new AuthenticatedUser(1L, 10L, "USER", null);

        holder.set(user);

        assertThat(holder.get()).isEqualTo(user);
    }

    // After the request ends, the filter calls clear() to remove the user.
    // This verifies that clear() actually works — if it didn't, the user data would
    // leak into the next request handled by the same thread.
    @Test
    void clear_removesUser() {
        holder.set(new AuthenticatedUser(1L, 10L, "USER", null));

        holder.clear();

        assertThat(holder.get()).isNull();
    }

    // This is the most important test. Each HTTP request runs on its own thread.
    // We store a user in the main thread and then check from a second thread that
    // it sees nothing — proving the ThreadLocal isolates data per thread.
    // If this failed, one user's identity could bleed into another user's request.
    @Test
    void threadIsolation_otherThreadSeesNull() throws InterruptedException {
        holder.set(new AuthenticatedUser(1L, 10L, "ADMIN", null));

        AtomicReference<AuthenticatedUser> otherThreadResult = new AtomicReference<>();
        Thread other = new Thread(() -> otherThreadResult.set(holder.get()));
        other.start();
        other.join();

        // Current thread still has its value
        assertThat(holder.get()).isNotNull();
        // Other thread sees nothing
        assertThat(otherThreadResult.get()).isNull();
    }
}
