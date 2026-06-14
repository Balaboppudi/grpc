package org.example.server;

import io.grpc.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.Arrays;

public class GrpcServerV2 {
    static Logger logger= LoggerFactory.getLogger(GrpcServerV2.class);
    private static Server server;
    private GrpcServerV2(){}
    final static GrpcServerV2 grpcServerV2=new GrpcServerV2();
    public  static GrpcServerV2  createServer(int port, BindableService...services){
         var s = ServerBuilder.forPort(port);

        Arrays.asList(services).forEach(s::addService);
        server = s.build();
       return grpcServerV2;

    }

    public  GrpcServerV2 startServer(){

      var services=  server.getServices().stream().map(ServerServiceDefinition::getServiceDescriptor).
                map(ServiceDescriptor::getName).toList();

        try {
             server.start();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        logger.info("Server started with port{} and services{}", server.getPort(), services);
        return this;
    }
    public void await()  {
        try {
            server.awaitTermination();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    public  void stop(){
        server.shutdown();
        logger.info("server stopped..!");
    }

}
