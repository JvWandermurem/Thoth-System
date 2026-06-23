terraform {
  required_providers {
    google = {
      source  = "hashicorp/google"
      version = "~> 5.0"
    }
  }
}

# IP público fixo
resource "google_compute_address" "main" {
  name   = "${var.project_name}-ip"
  region = var.region
}

# VM e2-medium
resource "google_compute_instance" "main" {
  name         = "${var.project_name}-vm"
  machine_type = "e2-medium"
  zone         = "${var.region}-a"

  boot_disk {
    initialize_params {
      image = "ubuntu-os-cloud/ubuntu-2204-lts"
      size  = 20
    }
  }

  network_interface {
    subnetwork = var.subnet_name
    access_config {
      nat_ip = google_compute_address.main.address
    }
  }

metadata = {
  ssh-keys       = "ubuntu:${var.ssh_public_key}"
  startup-script = file("${path.module}/cloud-init.sh")
}

  tags = ["${var.project_name}-vm"]
}