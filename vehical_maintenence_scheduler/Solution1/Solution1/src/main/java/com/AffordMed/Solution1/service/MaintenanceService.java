package com.AffordMed.Solution1.service;

import com.AffordMed.Solution1.dtos.Depot;
import com.AffordMed.Solution1.dtos.DepotResponse;
import com.AffordMed.Solution1.dtos.Vehicle;
import com.AffordMed.Solution1.dtos.VehicleResponse;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

@Service
public class MaintenanceService {

    private final RestTemplate restTemplate = new RestTemplate();

    public HashMap<String, Integer> schedule() {

        String token = "YOUR_TOKEN";

        String depotUrl = "http://4.224.186.213/evaluation-service/depots";
        String vehicleUrl = "http://4.224.186.213/evaluation-service/vehicles";

        HttpHeaders headers = new HttpHeaders();
        headers.set( "Authorization", "Bearer " + token );

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        // Fetch depots
        ResponseEntity<DepotResponse> depotResponse =
                restTemplate.exchange(
                        depotUrl,
                        HttpMethod.GET,
                        entity,
                        DepotResponse.class
                );

        List<Depot> depots = depotResponse.getBody().getDepots();

        // Fetch vehicles
        ResponseEntity<VehicleResponse> vehicleResponse =
                restTemplate.exchange(
                        vehicleUrl,
                        HttpMethod.GET,
                        entity,
                        VehicleResponse.class
                );

        List<Vehicle> vehicles = vehicleResponse.getBody().getVehicles();

        HashMap<String, Integer> result = new HashMap<>();

        int depotNumber = 1;

        for (Depot depot : depots) {

            int availableHours = depot.getMechanicHours();

            List<Vehicle> sortedVehicles =
                    vehicles.stream()
                            .sorted(
                                    Comparator.comparing(Vehicle::getDuration)
                                            .thenComparing(
                                                    Vehicle::getImpact,
                                                    Comparator.reverseOrder()
                                            )
                            )
                            .toList();

            int usedHours = 0;
            int score = 0;

            for (Vehicle vehicle : sortedVehicles) {

                usedHours += vehicle.getDuration();

                if (usedHours > availableHours) {
                    break;
                }

                score += vehicle.getImpact();
            }

            result.put("DepotId " + depotNumber, score);
            depotNumber++;
        }

        return result;
    }
}