class Harddiisk {
    String brand;

    public Harddiisk(String brand) {
        this.brand = brand;
    }
}

class Monitor {
    String resolusi;

    public Monitor(String resolusi) {
        this.resolusi = resolusi;
    }
}

public KomputerServer {
    Harddiisk harddiisk;
    Monitor monitor;

    public KomputerServer(Harddiisk harddiisk, Monitor monitor) {
        this.harddiisk = harddiisk;
        this.monitor = monitor;
    }
}