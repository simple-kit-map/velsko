package cx.ctt.skm;

import com.google.inject.Inject;
import com.velocitypowered.api.event.connection.ConnectionHandshakeEvent;
import com.velocitypowered.api.event.connection.LoginEvent;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyShutdownEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.proxy.ProxyServer;
import org.slf4j.Logger;

import javax.sql.ConnectionEvent;

@Plugin(
        id = "velsko",
        name = "velsko",
        version = "1.0-SNAPSHOT"
)
class Velsko {

    @Inject private final Logger logger;
    private final ProxyServer server;

    @Inject
    public Velsko(ProxyServer server, Logger logger) {
        this.server = server;
        this.logger = logger;
    }

    @Subscribe
    public void onProxyInitialization(ProxyInitializeEvent event) {
        logger.info("Proxy Initialize Event");
    }

    @Subscribe
    public void onProxyShutdown(ProxyShutdownEvent event) {
        logger.info("proxy Shutdown event");
    }

    @Subscribe
    public void onPlayerJoin(LoginEvent event) {
        logger.info("{} {}", event.getPlayer().getUsername(), event.getPlayer().getRawVirtualHost());
        logger.info("{} {}", event.getPlayer().getUsername(), event.getPlayer().getVirtualHost());
    }
    @Subscribe
    public void onPlayerJoinServer(ConnectionHandshakeEvent event){
        logger.info("handshake {}", event.getConnection().getRawVirtualHost());
        var a = event.getConnection();
//        com.velocitypowered.proxy.connection.client.InitialInboundConnection
        logger.info("handshake {}", event.getConnection().getVirtualHost());
    }
}
