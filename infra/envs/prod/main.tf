terraform {
  required_providers {
    google = {
      source  = "hashicorp/google"
      version = "~> 5.0"
    }
  }
}

provider "google" {
  project = var.project_id
  region  = var.region
}

module "network" {
  source       = "../../modules/network"
  project_name = "thoth"
  region       = var.region
}

module "compute" {
  source         = "../../modules/compute"
  project_name   = "thoth"
  region         = var.region
  subnet_name    = module.network.subnet_name
  ssh_public_key = file("~/.ssh/id_ed25519.pub")
}

output "vm_public_ip" {
  value = module.compute.public_ip
}