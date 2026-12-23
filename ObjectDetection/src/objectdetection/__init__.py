import time
from networktables import NetworkTablesInstance
from ultralytics import YOLO

import cv2


def main() -> None:
    running: bool = True

    nt = NetworkTablesInstance.getDefault()
    nt.setServerTeam(7553)
    nt.startClient("ObjClient")

    data_table = nt.getTable("CameraDataTable")

    caps = get_video_captures()

    while running:

        for c in caps:
            ret, frame = c.read()

            cv2.imshow("ah", frame)

        time.sleep(1)


def get_video_captures() -> list[cv2.VideoCapture]:
    caps: list[cv2.VideoCapture] = []

    for i in range(6):
        cap = cv2.VideoCapture(i)

        if cap.isOpened() and cap.read()[0]:
            caps.append(cap)
        else:
            cap.release()

    return caps
