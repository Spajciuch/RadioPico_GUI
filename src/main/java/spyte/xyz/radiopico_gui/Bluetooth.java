package spyte.xyz.radiopico_gui;

import org.simplejavable.Adapter;
import org.simplejavable.Peripheral;

import java.time.Duration;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

public class Bluetooth {
    private int device;

    public CompletableFuture<List<Peripheral>> scan(Duration timeout) {
        CompletableFuture<List<Peripheral>> future = new CompletableFuture<>();
        List<Adapter> adapters = Adapter.getAdapters();

        if (adapters.isEmpty()) {
            return CompletableFuture.failedFuture(new IllegalStateException("Bluetooth adapter not available"));
        }

        int timeoutMs = Math.toIntExact(timeout.toMillis());

        Adapter adapter = adapters.get(0);
        adapter.scanForAsync(timeoutMs);

        CompletableFuture.delayedExecutor(timeoutMs + 50, TimeUnit.MILLISECONDS)
                .execute(() -> {
                    for (Peripheral peripheral : adapter.scanGetResults()) {
                        System.out.println(peripheral.getIdentifier() + " [" + peripheral.getAddress() + "]");
                    }
                    List<Peripheral> foundDevices = adapter.scanGetResults();
                    future.complete(List.copyOf(foundDevices));
                });

        return future;
    }

//    public boolean ContainsPico(List<Peripheral> devices)
//    {
//        return devices.
//    }
}
